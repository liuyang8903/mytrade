package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.q;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ao0 {
    private static boolean f = false;
    private final m3 a;
    private final m3 b;
    private Uri c;
    private WeakReference d;
    private ho1 e;

    public ao0(b3 b3Var) {
        this.a = b3Var.F(new l3(), new a3() { // from class: yn0
            @Override // defpackage.a3
            public final void a(Object obj) {
                ao0.this.d(((Boolean) obj).booleanValue());
            }
        });
        this.b = b3Var.F(new j3(), new a3() { // from class: zn0
            @Override // defpackage.a3
            public final void a(Object obj) {
                ao0.this.c(((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(boolean z) {
        if (z) {
            f((Context) this.d.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(boolean z) {
        Uri uri;
        if (!z || (uri = this.c) == null) {
            return;
        }
        this.e.q(uri);
        this.c = null;
    }

    private void f(Context context) {
        if (context == null) {
            return;
        }
        Uri e = nu.e(context);
        this.c = e;
        this.a.a(e);
    }

    public q e(Context context) {
        this.e = new ho1();
        this.d = new WeakReference(context);
        if (!f) {
            f(context);
        } else if (i80.a(context, "android.permission.CAMERA") != 0) {
            this.b.a("android.permission.CAMERA");
        } else {
            f(context);
        }
        return this.e;
    }
}
