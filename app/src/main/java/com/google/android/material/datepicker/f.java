package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import defpackage.gb2;
import defpackage.j12;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class f {
    static j12 a(Long l, Long l2) {
        return b(l, l2, null);
    }

    static j12 b(Long l, Long l2, SimpleDateFormat simpleDateFormat) {
        if (l == null && l2 == null) {
            return j12.a(null, null);
        }
        if (l == null) {
            return j12.a(null, d(l2.longValue(), simpleDateFormat));
        }
        if (l2 == null) {
            return j12.a(d(l.longValue(), simpleDateFormat), null);
        }
        Calendar p = p.p();
        Calendar r = p.r();
        r.setTimeInMillis(l.longValue());
        Calendar r2 = p.r();
        r2.setTimeInMillis(l2.longValue());
        if (simpleDateFormat != null) {
            return j12.a(simpleDateFormat.format(new Date(l.longValue())), simpleDateFormat.format(new Date(l2.longValue())));
        }
        return r.get(1) == r2.get(1) ? r.get(1) == p.get(1) ? j12.a(g(l.longValue(), Locale.getDefault()), g(l2.longValue(), Locale.getDefault())) : j12.a(g(l.longValue(), Locale.getDefault()), n(l2.longValue(), Locale.getDefault())) : j12.a(n(l.longValue(), Locale.getDefault()), n(l2.longValue(), Locale.getDefault()));
    }

    static String c(long j) {
        return d(j, null);
    }

    static String d(long j, SimpleDateFormat simpleDateFormat) {
        return simpleDateFormat != null ? simpleDateFormat.format(new Date(j)) : q(j) ? f(j) : m(j);
    }

    static String e(Context context, long j, boolean z, boolean z2, boolean z3) {
        String j2 = j(j);
        if (z) {
            j2 = String.format(context.getString(gb2.T), j2);
        }
        return z2 ? String.format(context.getString(gb2.P), j2) : z3 ? String.format(context.getString(gb2.D), j2) : j2;
    }

    static String f(long j) {
        return g(j, Locale.getDefault());
    }

    static String g(long j, Locale locale) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return p.l(locale).format(new Date(j));
        }
        format = p.c(locale).format(new Date(j));
        return format;
    }

    static String h(long j) {
        return i(j, Locale.getDefault());
    }

    static String i(long j, Locale locale) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return p.j(locale).format(new Date(j));
        }
        format = p.m(locale).format(new Date(j));
        return format;
    }

    static String j(long j) {
        return q(j) ? h(j) : o(j);
    }

    static String k(Context context, int i) {
        return p.p().get(1) == i ? String.format(context.getString(gb2.I), Integer.valueOf(i)) : String.format(context.getString(gb2.J), Integer.valueOf(i));
    }

    static String l(long j) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return DateUtils.formatDateTime(null, j, 8228);
        }
        format = p.u(Locale.getDefault()).format(new Date(j));
        return format;
    }

    static String m(long j) {
        return n(j, Locale.getDefault());
    }

    static String n(long j, Locale locale) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return p.k(locale).format(new Date(j));
        }
        format = p.t(locale).format(new Date(j));
        return format;
    }

    static String o(long j) {
        return p(j, Locale.getDefault());
    }

    static String p(long j, Locale locale) {
        String format;
        if (Build.VERSION.SDK_INT < 24) {
            return p.j(locale).format(new Date(j));
        }
        format = p.v(locale).format(new Date(j));
        return format;
    }

    private static boolean q(long j) {
        Calendar p = p.p();
        Calendar r = p.r();
        r.setTimeInMillis(j);
        return p.get(1) == r.get(1);
    }
}
