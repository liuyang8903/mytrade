package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.q;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class gl0 {
    private static boolean f = false;
    private final t3 a;
    private final t3 b;
    private Uri c;
    private WeakReference d;
    private gi1 e;

    public gl0(i3 i3Var) {
        this.a = i3Var.D(new s3(), new h3() { // from class: el0
            @Override // defpackage.h3
            public final void a(Object obj) {
                gl0.this.d(((Boolean) obj).booleanValue());
            }
        });
        this.b = i3Var.D(new q3(), new h3() { // from class: fl0
            @Override // defpackage.h3
            public final void a(Object obj) {
                gl0.this.c(((Boolean) obj).booleanValue());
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
        Uri e = vt.e(context);
        this.c = e;
        this.a.a(e);
    }

    public q e(Context context) {
        this.e = new gi1();
        this.d = new WeakReference(context);
        if (!f) {
            f(context);
        } else if (c70.a(context, "android.permission.CAMERA") != 0) {
            this.b.a("android.permission.CAMERA");
        } else {
            f(context);
        }
        return this.e;
    }
}
