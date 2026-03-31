package defpackage;

import android.app.Application;
import android.app.Service;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class po2 implements yw0 {
    private final Service m;
    private Object n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        oo2 a();
    }

    public po2(Service service) {
        this.m = service;
    }

    private Object a() {
        Application application = this.m.getApplication();
        z42.d(application instanceof yw0, "Hilt service must be attached to an @HiltAndroidApp Application. Found: %s", application.getClass());
        return ((a) il0.a(application, a.class)).a().a(this.m).build();
    }

    @Override // defpackage.yw0
    public Object e() {
        if (this.n == null) {
            this.n = a();
        }
        return this.n;
    }
}
