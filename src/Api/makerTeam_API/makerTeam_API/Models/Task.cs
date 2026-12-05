using System;
using System.Collections.Generic;

namespace makerTeam_API.Models;

public partial class Task
{
    public Guid TaskId { get; set; }

    public string Name { get; set; } = null!;

    public string? Description { get; set; }

    public int Point { get; set; }

    public int PeopleCount { get; set; }

    public int Status { get; set; }

    public DateTimeOffset CreateTime { get; set; }

    public virtual ICollection<TaskRecord> TaskRecords { get; set; } = new List<TaskRecord>();
}
