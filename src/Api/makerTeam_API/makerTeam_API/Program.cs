using makerTeam_API.Models;
using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Conventions;

var builder = WebApplication.CreateBuilder(args);
builder.Services.AddSwaggerGen();
builder.Services.AddDbContext<MakerTeamContext>();
builder.WebHost.UseUrls("http://192.168.0.67:5102");
// Add services to the container.

var app = builder.Build();
app.UseSwaggerUI();
app.UseSwagger();

// Configure the HTTP request pipeline.

app.MapPost("login", async (MakerTeamContext db, LoginRequest loginRequest) =>
{
    var account = await db.Accounts.FirstOrDefaultAsync(x=>x.Username==loginRequest.username&&x.Password==loginRequest.password);
    if (account == null)
    {
        return Results.BadRequest("帳號或密碼錯誤");
    }
    if (account != null && account.IsGraduate == 1)
    {
        return Results.BadRequest("恭喜你畢業了，不用再接任務了");
    }
    return Results.Ok(account.AccountNo);
});

app.MapPost("register", async (MakerTeamContext db, RegisterRequest request) =>
{
    if (string.IsNullOrEmpty(request.username)||string.IsNullOrEmpty(request.password))
    {
        return Results.BadRequest("請輸入完整");
    }
    string username = request.username;
    string password = request.password;
    List<String> usernames =await db.Accounts.Select(x=>x.Username).ToListAsync();
    if (usernames.Contains(username)) return Results.BadRequest("使用者名稱已被使用");
  
  
    Account account = new Account()
    {
        Username = username,
        Password = password,
        Nickname=null,
        Role = 0,
        CreateDateTime = DateTimeOffset.Now,
        IsGraduate = 0,
        Point = 0,
        Status = 0
    };
    db.Accounts.Add(account);
    db.SaveChanges();
    return Results.Ok("註冊成功");
});

app.MapGet("detectRole", async (MakerTeamContext db, string inputNo) =>
{
    if (!int.TryParse(inputNo, out int accountNo)) return Results.StatusCode(500);
    var account = await db.Accounts.FirstOrDefaultAsync(x => x.AccountNo == accountNo);
    if (account.Role == 2) return Results.StatusCode(200);
    if (account.Role == 1) return Results.StatusCode(100);
    else return Results.StatusCode(300);
});

app.Run();

record LoginRequest(string username,string password);
record RegisterRequest(string username,string password);