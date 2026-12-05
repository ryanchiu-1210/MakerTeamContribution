using System;
using System.Collections.Generic;

namespace makerTeam_API.Models;

public partial class TaskRecord
{
    public Guid TaskRecordId { get; set; }

    public Guid TaskId { get; set; }

    public int AccountNo { get; set; }

    public int Status { get; set; }

    public DateTimeOffset CreateTime { get; set; }

    public DateTimeOffset? CompleteTime { get; set; }

    public virtual Account AccountNoNavigation { get; set; } = null!;

    public virtual Task Task { get; set; } = null!;
}
