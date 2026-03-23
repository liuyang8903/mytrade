package defpackage;

import android.app.Application;
import android.app.Service;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class nd2 implements ws0 {
    private final Service m;
    private Object n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        md2 a();
    }

    public nd2(Service service) {
        this.m = service;
    }

    private Object a() {
        Application application = this.m.getApplication();
        mw1.d(application instanceof ws0, "Hilt service must be attached to an @HiltAndroidApp Application. Found: %s", application.getClass());
        return ((a) vi0.a(application, a.class)).a().a(this.m).build();
    }

    @Override // defpackage.ws0
    public Object e() {
        if (this.n == null) {
            this.n = a();
        }
        return this.n;
    }
}
