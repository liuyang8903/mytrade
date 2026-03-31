package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class n4 implements m4 {
    private static volatile m4 c;
    final h7 a;
    final Map b;

    n4(h7 h7Var) {
        x42.l(h7Var);
        this.a = h7Var;
        this.b = new ConcurrentHashMap();
    }

    public static m4 c(vp0 vp0Var, Context context, qv2 qv2Var) {
        x42.l(vp0Var);
        x42.l(context);
        x42.l(qv2Var);
        x42.l(context.getApplicationContext());
        if (c == null) {
            synchronized (n4.class) {
                try {
                    if (c == null) {
                        Bundle bundle = new Bundle(1);
                        if (vp0Var.t()) {
                            qv2Var.a(pb0.class, new Executor() { // from class: cr3
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new wl0() { // from class: tu3
                                @Override // defpackage.wl0
                                public final void a(sl0 sl0Var) {
                                    n4.d(sl0Var);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", vp0Var.s());
                        }
                        c = new n4(kz3.q(context, null, null, null, bundle).n());
                    }
                } finally {
                }
            }
        }
        return c;
    }

    static /* synthetic */ void d(sl0 sl0Var) {
        throw null;
    }

    @Override // defpackage.m4
    public void a(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (vw3.d(str) && vw3.c(str2, bundle) && vw3.b(str, str2, bundle)) {
            vw3.a(str, str2, bundle);
            this.a.a(str, str2, bundle);
        }
    }

    @Override // defpackage.m4
    public void b(String str, String str2, Object obj) {
        if (vw3.d(str) && vw3.e(str, str2)) {
            this.a.b(str, str2, obj);
        }
    }
}
