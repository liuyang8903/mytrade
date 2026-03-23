package com.google.android.gms.measurement.internal;

import defpackage.ri3;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class y2 {
    private static final Object h = new Object();
    private final String a;
    private final v2 b;
    private final Object c;
    private final Object d;
    private final Object e = new Object();
    private volatile Object f = null;
    private volatile Object g = null;

    /* synthetic */ y2(String str, Object obj, Object obj2, v2 v2Var, ri3 ri3Var) {
        this.a = str;
        this.c = obj;
        this.d = obj2;
        this.b = v2Var;
    }

    public final Object a(Object obj) {
        List<y2> list;
        synchronized (this.e) {
        }
        if (obj != null) {
            return obj;
        }
        if (w2.a == null) {
            return this.c;
        }
        synchronized (h) {
            try {
                if (c.a()) {
                    return this.g == null ? this.c : this.g;
                }
                try {
                    list = z2.a;
                    for (y2 y2Var : list) {
                        if (c.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object obj2 = null;
                        try {
                            v2 v2Var = y2Var.b;
                            if (v2Var != null) {
                                obj2 = v2Var.a();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (h) {
                            y2Var.g = obj2;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                v2 v2Var2 = this.b;
                if (v2Var2 == null) {
                    return this.c;
                }
                try {
                    return v2Var2.a();
                } catch (IllegalStateException unused3) {
                    return this.c;
                } catch (SecurityException unused4) {
                    return this.c;
                }
            } finally {
            }
        }
    }

    public final String b() {
        return this.a;
    }
}
