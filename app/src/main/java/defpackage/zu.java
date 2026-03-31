package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import net.metaquotes.channels.f;
import net.metaquotes.channels.h;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zu extends fx0 {
    private final h81 a;
    private final f b;
    private final pi c;
    private final Handler d;

    public zu(h81 h81Var, f fVar, pi piVar) {
        k61.e(h81Var, "journal");
        k61.e(fVar, "authManager");
        k61.e(piVar, "cdn");
        this.a = h81Var;
        this.b = fVar;
        this.c = piVar;
        this.d = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(ru ruVar, h hVar) {
        ruVar.a().a(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(ru ruVar, IOException iOException) {
        ruVar.a().b(iOException);
    }

    @Override // defpackage.fx0
    protected Class c() {
        return ru.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.fx0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(final ru ruVar) {
        k61.e(ruVar, "command");
        String a = this.c.a();
        if (a == null || a.length() == 0) {
            this.a.a("Chat", "Unable to authorize user: " + ruVar.b() + ". CDN API URL is not defined.");
            return;
        }
        try {
            final h b = this.b.b(ruVar.b(), ruVar.c(), a);
            this.d.post(new Runnable() { // from class: xu
                @Override // java.lang.Runnable
                public final void run() {
                    zu.h(ru.this, b);
                }
            });
        } catch (IOException e) {
            this.a.a("Chat", "Unable to authorize user: " + ruVar.b() + ". [" + e.getMessage() + "]");
            this.d.post(new Runnable() { // from class: yu
                @Override // java.lang.Runnable
                public final void run() {
                    zu.i(ru.this, e);
                }
            });
        }
    }
}
