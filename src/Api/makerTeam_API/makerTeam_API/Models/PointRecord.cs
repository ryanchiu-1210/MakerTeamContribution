using System;
using System.Collections.Generic;

namespace makerTeam_API.Models;

public partial class PointRecord
{
    public Guid PointRecordId { get; set; }

    public int Plus { get; set; }

    public int Amount { get; set; }

    public int AccountNo { get; set; }

    public DateTimeOffset Time { get; set; }

    public virtual Account AccountNoNavigation { get; set; } = null!;
}
