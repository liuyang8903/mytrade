package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import net.metaquotes.channels.f;
import net.metaquotes.channels.h;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class dy0 extends fx0 {
    private final f a;
    private final Handler b;

    public dy0(f fVar) {
        k61.e(fVar, "authManager");
        this.a = fVar;
        this.b = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(ay0 ay0Var, h hVar) {
        ay0Var.b().a(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(ay0 ay0Var, IOException iOException) {
        ay0Var.b().b(iOException);
    }

    @Override // defpackage.fx0
    protected Class c() {
        return ay0.class;
    }

    @Override // defpackage.fx0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(final ay0 ay0Var) {
        k61.e(ay0Var, "command");
        try {
            final h a = this.a.a(ay0Var.a());
            this.b.post(new Runnable() { // from class: by0
                @Override // java.lang.Runnable
                public final void run() {
                    dy0.h(ay0.this, a);
                }
            });
        } catch (IOException e) {
            this.b.post(new Runnable() { // from class: cy0
                @Override // java.lang.Runnable
                public final void run() {
                    dy0.i(ay0.this, e);
                }
            });
        }
    }
}
