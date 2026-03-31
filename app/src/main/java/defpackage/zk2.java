package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zk2 extends fx0 {
    private gn a;
    private final Handler b;

    public zk2(gn gnVar) {
        k61.e(gnVar, "backend");
        this.a = gnVar;
        this.b = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(af2 af2Var, List list) {
        af2Var.a(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(af2 af2Var, Exception exc) {
        af2Var.b(exc);
    }

    @Override // defpackage.fx0
    protected Class c() {
        return wk2.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.fx0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(wk2 wk2Var) {
        k61.e(wk2Var, "command");
        final ArrayList arrayList = new ArrayList();
        final af2 a = wk2Var.a();
        try {
            this.a.nativeSearch(wk2Var.b(), arrayList);
            this.b.post(new Runnable() { // from class: xk2
                @Override // java.lang.Runnable
                public final void run() {
                    zk2.h(af2.this, arrayList);
                }
            });
        } catch (Exception e) {
            this.b.post(new Runnable() { // from class: yk2
                @Override // java.lang.Runnable
                public final void run() {
                    zk2.i(af2.this, e);
                }
            });
        }
    }
}
