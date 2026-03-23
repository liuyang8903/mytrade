package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import net.metaquotes.channels.f;
import net.metaquotes.channels.h;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class zt0 extends bt0 {
    private final f a;
    private final Handler b;

    public zt0(f fVar) {
        v11.e(fVar, "authManager");
        this.a = fVar;
        this.b = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(wt0 wt0Var, h hVar) {
        wt0Var.b().a(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(wt0 wt0Var, IOException iOException) {
        wt0Var.b().b(iOException);
    }

    @Override // defpackage.bt0
    protected Class c() {
        return wt0.class;
    }

    @Override // defpackage.bt0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(final wt0 wt0Var) {
        v11.e(wt0Var, "command");
        try {
            final h a = this.a.a(wt0Var.a());
            this.b.post(new Runnable() { // from class: xt0
                @Override // java.lang.Runnable
                public final void run() {
                    zt0.h(wt0.this, a);
                }
            });
        } catch (IOException e) {
            this.b.post(new Runnable() { // from class: yt0
                @Override // java.lang.Runnable
                public final void run() {
                    zt0.i(wt0.this, e);
                }
            });
        }
    }
}
