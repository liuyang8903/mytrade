package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class o {
    private static final o c = new o(null, null);
    private final Long a;
    private final TimeZone b;

    private o(Long l, TimeZone timeZone) {
        this.a = l;
        this.b = timeZone;
    }

    static o c() {
        return c;
    }

    Calendar a() {
        return b(this.b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = this.a;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        return calendar;
    }
}
