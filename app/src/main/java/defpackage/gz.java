package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import net.metaquotes.channels.f;
import net.metaquotes.channels.h;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gz extends fx0 {
    private final f a;
    private final Handler b;

    public gz(f fVar) {
        k61.e(fVar, "authManager");
        this.a = fVar;
        this.b = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(dz dzVar, h hVar) {
        dzVar.a().a(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(dz dzVar, IOException iOException) {
        dzVar.a().b(iOException);
    }

    @Override // defpackage.fx0
    protected Class c() {
        return dz.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.fx0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(final dz dzVar) {
        k61.e(dzVar, "command");
        try {
            final h n = this.a.n(dzVar.c(), dzVar.b());
            this.b.post(new Runnable() { // from class: ez
                @Override // java.lang.Runnable
                public final void run() {
                    gz.h(dz.this, n);
                }
            });
        } catch (IOException e) {
            this.b.post(new Runnable() { // from class: fz
                @Override // java.lang.Runnable
                public final void run() {
                    gz.i(dz.this, e);
                }
            });
        }
    }
}
