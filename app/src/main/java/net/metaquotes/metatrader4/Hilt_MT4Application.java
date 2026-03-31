package net.metaquotes.metatrader4;

import android.app.Application;
import defpackage.j50;
import defpackage.l7;
import defpackage.l83;
import defpackage.m7;
import defpackage.mf1;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class Hilt_MT4Application extends Application implements zw0 {
    private boolean m = false;
    private final l7 n = new l7(new a());

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements j50 {
        a() {
        }

        @Override // defpackage.j50
        public Object get() {
            return net.metaquotes.metatrader4.a.a().a(new m7(Hilt_MT4Application.this)).b();
        }
    }

    public final l7 a() {
        return this.n;
    }

    protected void b() {
        if (this.m) {
            return;
        }
        this.m = true;
        ((mf1) e()).b((MT4Application) l83.a(this));
    }

    @Override // defpackage.yw0
    public final Object e() {
        return a().e();
    }

    @Override // android.app.Application
    public void onCreate() {
        b();
        super.onCreate();
    }
}
