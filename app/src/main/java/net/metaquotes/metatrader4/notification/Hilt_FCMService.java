package net.metaquotes.metatrader4.notification;

import com.google.firebase.messaging.FirebaseMessagingService;
import defpackage.hl0;
import defpackage.nd2;
import defpackage.xs0;
import defpackage.xu2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class Hilt_FCMService extends FirebaseMessagingService implements xs0 {
    private volatile nd2 t;
    private final Object u = new Object();
    private boolean v = false;

    @Override // defpackage.ws0
    public final Object e() {
        return v().e();
    }

    @Override // android.app.Service
    public void onCreate() {
        x();
        super.onCreate();
    }

    public final nd2 v() {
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

    protected nd2 w() {
        return new nd2(this);
    }

    protected void x() {
        if (this.v) {
            return;
        }
        this.v = true;
        ((hl0) e()).b((FCMService) xu2.a(this));
    }
}
