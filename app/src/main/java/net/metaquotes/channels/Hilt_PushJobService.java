package net.metaquotes.channels;

import android.app.job.JobService;
import defpackage.l83;
import defpackage.o82;
import defpackage.po2;
import defpackage.zw0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class Hilt_PushJobService extends JobService implements zw0 {
    private volatile po2 m;
    private final Object n = new Object();
    private boolean o = false;

    public final po2 a() {
        if (this.m == null) {
            synchronized (this.n) {
                try {
                    if (this.m == null) {
                        this.m = b();
                    }
                } finally {
                }
            }
        }
        return this.m;
    }

    protected po2 b() {
        return new po2(this);
    }

    protected void c() {
        if (this.o) {
            return;
        }
        this.o = true;
        ((o82) e()).a((PushJobService) l83.a(this));
    }

    @Override // defpackage.yw0
    public final Object e() {
        return a().e();
    }

    @Override // android.app.Service
    public void onCreate() {
        c();
        super.onCreate();
    }
}
