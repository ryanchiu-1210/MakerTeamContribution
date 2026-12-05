using System;
using System.Collections.Generic;
using Microsoft.EntityFrameworkCore;

namespace makerTeam_API.Models;

public partial class MakerTeamContext : DbContext
{
    public MakerTeamContext()
    {
    }

    public MakerTeamContext(DbContextOptions<MakerTeamContext> options)
        : base(options)
    {
    }

    public virtual DbSet<Account> Accounts { get; set; }

    public virtual DbSet<PointRecord> PointRecords { get; set; }

    public virtual DbSet<Task> Tasks { get; set; }

    public virtual DbSet<TaskRecord> TaskRecords { get; set; }

    protected override void OnConfiguring(DbContextOptionsBuilder optionsBuilder)
#warning To protect potentially sensitive information in your connection string, you should move it out of source code. You can avoid scaffolding the connection string by using the Name= syntax to read it from configuration - see https://go.microsoft.com/fwlink/?linkid=2131148. For more guidance on storing connection strings, see https://go.microsoft.com/fwlink/?LinkId=723263.
        => optionsBuilder.UseSqlServer("Data Source=ryan_vivobook\\mssqlserver11;Initial Catalog=MakerTeam;Integrated Security=True;Trust Server Certificate=True");

    protected override void OnModelCreating(ModelBuilder modelBuilder)
    {
        modelBuilder.Entity<Account>(entity =>
        {
            entity.HasKey(e => e.AccountNo);

            entity.ToTable("Account");

            entity.Property(e => e.Nickname).HasMaxLength(255);
            entity.Property(e => e.Password).HasMaxLength(255);
            entity.Property(e => e.Username).HasMaxLength(255);
        });

        modelBuilder.Entity<PointRecord>(entity =>
        {
            entity
                .HasNoKey()
                .ToTable("PointRecord");

            entity.HasOne(d => d.AccountNoNavigation).WithMany()
                .HasForeignKey(d => d.AccountNo)
                .OnDelete(DeleteBehavior.ClientSetNull)
                .HasConstraintName("FK_PointRecord_Account");
        });

        modelBuilder.Entity<Task>(entity =>
        {
            entity.ToTable("Task");

            entity.Property(e => e.TaskId).ValueGeneratedNever();
            entity.Property(e => e.Description).HasMaxLength(255);
            entity.Property(e => e.Name)
                .HasMaxLength(10)
                .IsFixedLength();
        });

        modelBuilder.Entity<TaskRecord>(entity =>
        {
            entity.ToTable("TaskRecord");

            entity.Property(e => e.TaskRecordId).ValueGeneratedNever();

            entity.HasOne(d => d.AccountNoNavigation).WithMany(p => p.TaskRecords)
                .HasForeignKey(d => d.AccountNo)
                .OnDelete(DeleteBehavior.ClientSetNull)
                .HasConstraintName("FK_TaskRecord_Account");

            entity.HasOne(d => d.Task).WithMany(p => p.TaskRecords)
                .HasForeignKey(d => d.TaskId)
                .OnDelete(DeleteBehavior.ClientSetNull)
                .HasConstraintName("FK_TaskRecord_Task");
        });

        OnModelCreatingPartial(modelBuilder);
    }

    partial void OnModelCreatingPartial(ModelBuilder modelBuilder);
}
