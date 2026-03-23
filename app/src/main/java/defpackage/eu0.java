package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import net.metaquotes.channels.f;
import net.metaquotes.channels.h;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class eu0 extends bt0 {
    private final f a;
    private final Handler b;

    public eu0(f fVar) {
        v11.e(fVar, "authManager");
        this.a = fVar;
        this.b = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(bu0 bu0Var, h hVar) {
        bu0Var.b().a(new j20(bu0Var, hVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(bu0 bu0Var, IOException iOException) {
        bu0Var.b().b(iOException);
    }

    @Override // defpackage.bt0
    protected Class c() {
        return bu0.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.bt0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(final bu0 bu0Var) {
        v11.e(bu0Var, "command");
        try {
            final h o = this.a.o(bu0Var.d(), bu0Var.a());
            this.b.post(new Runnable() { // from class: cu0
                @Override // java.lang.Runnable
                public final void run() {
                    eu0.h(bu0.this, o);
                }
            });
        } catch (IOException e) {
            this.b.post(new Runnable() { // from class: du0
                @Override // java.lang.Runnable
                public final void run() {
                    eu0.i(bu0.this, e);
                }
            });
        }
    }
}
