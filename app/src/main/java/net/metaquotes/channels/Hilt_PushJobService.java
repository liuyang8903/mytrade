package net.metaquotes.channels;

import android.app.job.JobService;
import defpackage.dz1;
import defpackage.nd2;
import defpackage.xs0;
import defpackage.xu2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class Hilt_PushJobService extends JobService implements xs0 {
    private volatile nd2 m;
    private final Object n = new Object();
    private boolean o = false;

    public final nd2 a() {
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

    protected nd2 b() {
        return new nd2(this);
    }

    protected void c() {
        if (this.o) {
            return;
        }
        this.o = true;
        ((dz1) e()).a((PushJobService) xu2.a(this));
    }

    @Override // defpackage.ws0
    public final Object e() {
        return a().e();
    }

    @Override // android.app.Service
    public void onCreate() {
        c();
        super.onCreate();
    }
}
