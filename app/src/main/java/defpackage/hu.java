package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import net.metaquotes.channels.f;
import net.metaquotes.channels.h;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class hu extends bt0 {
    private final n31 a;
    private final f b;
    private final zh c;
    private final Handler d;

    public hu(n31 n31Var, f fVar, zh zhVar) {
        v11.e(n31Var, "journal");
        v11.e(fVar, "authManager");
        v11.e(zhVar, "cdn");
        this.a = n31Var;
        this.b = fVar;
        this.c = zhVar;
        this.d = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(zt ztVar, h hVar) {
        ztVar.a().a(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(zt ztVar, IOException iOException) {
        ztVar.a().b(iOException);
    }

    @Override // defpackage.bt0
    protected Class c() {
        return zt.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.bt0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(final zt ztVar) {
        v11.e(ztVar, "command");
        String a = this.c.a();
        if (a == null || a.length() == 0) {
            this.a.a("Chat", "Unable to authorize user: " + ztVar.b() + ". CDN API URL is not defined.");
            return;
        }
        try {
            final h b = this.b.b(ztVar.b(), ztVar.c(), a);
            this.d.post(new Runnable() { // from class: fu
                @Override // java.lang.Runnable
                public final void run() {
                    hu.h(zt.this, b);
                }
            });
        } catch (IOException e) {
            this.a.a("Chat", "Unable to authorize user: " + ztVar.b() + ". [" + e.getMessage() + "]");
            this.d.post(new Runnable() { // from class: gu
                @Override // java.lang.Runnable
                public final void run() {
                    hu.i(zt.this, e);
                }
            });
        }
    }
}
