package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import net.metaquotes.channels.f;
import net.metaquotes.channels.h;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class iy0 extends fx0 {
    private final f a;
    private final Handler b;

    public iy0(f fVar) {
        k61.e(fVar, "authManager");
        this.a = fVar;
        this.b = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(fy0 fy0Var, h hVar) {
        fy0Var.b().a(new j30(fy0Var, hVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(fy0 fy0Var, IOException iOException) {
        fy0Var.b().b(iOException);
    }

    @Override // defpackage.fx0
    protected Class c() {
        return fy0.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.fx0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(final fy0 fy0Var) {
        k61.e(fy0Var, "command");
        try {
            final h o = this.a.o(fy0Var.d(), fy0Var.a());
            this.b.post(new Runnable() { // from class: gy0
                @Override // java.lang.Runnable
                public final void run() {
                    iy0.h(fy0.this, o);
                }
            });
        } catch (IOException e) {
            this.b.post(new Runnable() { // from class: hy0
                @Override // java.lang.Runnable
                public final void run() {
                    iy0.i(fy0.this, e);
                }
            });
        }
    }
}
