package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class t4 implements s4 {
    private static volatile s4 c;
    final k7 a;
    final Map b;

    t4(k7 k7Var) {
        kw1.l(k7Var);
        this.a = k7Var;
        this.b = new ConcurrentHashMap();
    }

    public static s4 c(km0 km0Var, Context context, rj2 rj2Var) {
        kw1.l(km0Var);
        kw1.l(context);
        kw1.l(rj2Var);
        kw1.l(context.getApplicationContext());
        if (c == null) {
            synchronized (t4.class) {
                try {
                    if (c == null) {
                        Bundle bundle = new Bundle(1);
                        if (km0Var.t()) {
                            rj2Var.a(y90.class, new Executor() { // from class: ya3
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new jj0() { // from class: pe3
                                @Override // defpackage.jj0
                                public final void a(fj0 fj0Var) {
                                    t4.d(fj0Var);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", km0Var.s());
                        }
                        c = new t4(gj3.q(context, null, null, null, bundle).n());
                    }
                } finally {
                }
            }
        }
        return c;
    }

    static /* synthetic */ void d(fj0 fj0Var) {
        throw null;
    }

    @Override // defpackage.s4
    public void a(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (rg3.d(str) && rg3.c(str2, bundle) && rg3.b(str, str2, bundle)) {
            rg3.a(str, str2, bundle);
            this.a.a(str, str2, bundle);
        }
    }

    @Override // defpackage.s4
    public void b(String str, String str2, Object obj) {
        if (rg3.d(str) && rg3.e(str, str2)) {
            this.a.b(str, str2, obj);
        }
    }
}
