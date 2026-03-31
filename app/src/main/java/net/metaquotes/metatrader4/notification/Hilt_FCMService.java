package net.metaquotes.metatrader4.notification;

import com.google.firebase.messaging.FirebaseMessagingService;
import defpackage.bo0;
import defpackage.l83;
import defpackage.po2;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class Hilt_FCMService extends FirebaseMessagingService implements zw0 {
    private volatile po2 t;
    private final Object u = new Object();
    private boolean v = false;

    @Override // defpackage.yw0
    public final Object e() {
        return v().e();
    }

    @Override // android.app.Service
    public void onCreate() {
        x();
        super.onCreate();
    }

    public final po2 v() {
        if (this.t == null) {
            synchronized (this.u) {
                try {
                    if (this.t == null) {
                        this.t = w();
                    }
                } finally {
                }
            }
        }
        return this.t;
    }

    protected po2 w() {
        return new po2(this);
    }

    protected void x() {
        if (this.v) {
            return;
        }
        this.v = true;
        ((bo0) e()).b((FCMService) l83.a(this));
    }
}
