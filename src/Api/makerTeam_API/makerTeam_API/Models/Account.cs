using System;
using System.Collections.Generic;

namespace makerTeam_API.Models;

public partial class Account
{
    public int AccountNo { get; set; }

    public string Username { get; set; } = null!;

    public string? Nickname { get; set; } = null!;

    public string Password { get; set; } = null!;

    public int Role { get; set; }

    public DateTimeOffset CreateDateTime { get; set; }

    public int IsGraduate { get; set; }

    public long Point { get; set; }

    public int Status { get; set; }

    public virtual ICollection<TaskRecord> TaskRecords { get; set; } = new List<TaskRecord>();
}
