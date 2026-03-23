package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import defpackage.kw1;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class x1 extends x2 {
    private final Map b;
    private final Map c;
    private long d;

    public x1(n4 n4Var) {
        super(n4Var);
        this.c = new defpackage.c8();
        this.b = new defpackage.c8();
    }

    static /* synthetic */ void i(x1 x1Var, String str, long j) {
        x1Var.h();
        kw1.f(str);
        if (x1Var.c.isEmpty()) {
            x1Var.d = j;
        }
        Integer num = (Integer) x1Var.c.get(str);
        if (num != null) {
            x1Var.c.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (x1Var.c.size() >= 100) {
            x1Var.a.b().w().a("Too many ads visible");
        } else {
            x1Var.c.put(str, 1);
            x1Var.b.put(str, Long.valueOf(j));
        }
    }

    static /* synthetic */ void j(x1 x1Var, String str, long j) {
        x1Var.h();
        kw1.f(str);
        Integer num = (Integer) x1Var.c.get(str);
        if (num == null) {
            x1Var.a.b().r().b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        r6 s = x1Var.a.K().s(false);
        int intValue = num.intValue() - 1;
        if (intValue != 0) {
            x1Var.c.put(str, Integer.valueOf(intValue));
            return;
        }
        x1Var.c.remove(str);
        Long l = (Long) x1Var.b.get(str);
        if (l == null) {
            x1Var.a.b().r().a("First ad unit exposure time was never set");
        } else {
            long longValue = l.longValue();
            x1Var.b.remove(str);
            x1Var.p(str, j - longValue, s);
        }
        if (x1Var.c.isEmpty()) {
            long j2 = x1Var.d;
            if (j2 == 0) {
                x1Var.a.b().r().a("First ad exposure time was never set");
            } else {
                x1Var.o(j - j2, s);
                x1Var.d = 0L;
            }
        }
    }

    private final void o(long j, r6 r6Var) {
        if (r6Var == null) {
            this.a.b().v().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.a.b().v().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        k9.y(r6Var, bundle, true);
        this.a.I().u("am", "_xa", bundle);
    }

    private final void p(String str, long j, r6 r6Var) {
        if (r6Var == null) {
            this.a.b().v().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.a.b().v().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        k9.y(r6Var, bundle, true);
        this.a.I().u("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(long j) {
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            this.b.put((String) it.next(), Long.valueOf(j));
        }
        if (this.b.isEmpty()) {
            return;
        }
        this.d = j;
    }

    public final void l(String str, long j) {
        if (str == null || str.length() == 0) {
            this.a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.a.a().z(new a(this, str, j));
        }
    }

    public final void m(String str, long j) {
        if (str == null || str.length() == 0) {
            this.a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.a.a().z(new v(this, str, j));
        }
    }

    public final void n(long j) {
        r6 s = this.a.K().s(false);
        for (String str : this.b.keySet()) {
            p(str, j - ((Long) this.b.get(str)).longValue(), s);
        }
        if (!this.b.isEmpty()) {
            o(j - this.d, s);
        }
        q(j);
    }
}
