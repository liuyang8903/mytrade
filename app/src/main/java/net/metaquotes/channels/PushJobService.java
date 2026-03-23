package net.metaquotes.channels;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import defpackage.ae0;
import defpackage.c30;
import defpackage.g52;
import defpackage.l80;
import defpackage.m80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.oh;
import defpackage.qu2;
import defpackage.sa0;
import defpackage.sh;
import defpackage.v11;
import defpackage.vj2;
import defpackage.w11;
import defpackage.zr0;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class PushJobService extends Hilt_PushJobService {
    public static final a s = new a(null);
    public b2 p;
    private final c30 q;
    private final l80 r;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final void a(Context context, Intent intent) {
            v11.e(context, "context");
            v11.e(intent, "intent");
            JobInfo.Builder overrideDeadline = new JobInfo.Builder(1, new ComponentName(context, (Class<?>) PushJobService.class)).setRequiredNetworkType(1).setMinimumLatency(0L).setOverrideDeadline(TimeUnit.SECONDS.toMillis(20L));
            PersistableBundle a = sh.a(intent.getExtras());
            a.putString("intent_action", intent.getAction());
            overrideDeadline.setExtras(a);
            Object systemService = context.getSystemService("jobscheduler");
            v11.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            ((JobScheduler) systemService).schedule(overrideDeadline.build());
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;
        final /* synthetic */ JobParameters s;
        final /* synthetic */ PushJobService t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(JobParameters jobParameters, PushJobService pushJobService, n70 n70Var) {
            super(2, n70Var);
            this.s = jobParameters;
            this.t = pushJobService;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((b) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return PushJobService.this.new b(this.s, this.t, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            try {
                if (i == 0) {
                    g52.b(obj);
                    b2 d = PushJobService.this.d();
                    PersistableBundle extras = this.s.getExtras();
                    PushJobService pushJobService = this.t;
                    this.q = 1;
                    obj = d.d(extras, pushJobService, this);
                    if (obj == c) {
                        return c;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g52.b(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    PushJobService.this.jobFinished(this.s, false);
                    return qu2.a;
                }
            } catch (RuntimeException unused) {
            }
            return qu2.a;
        }
    }

    public PushJobService() {
        c30 b2 = vj2.b(null, 1, null);
        this.q = b2;
        this.r = m80.a(ae0.b().N(b2));
    }

    public final b2 d() {
        b2 b2Var = this.p;
        if (b2Var != null) {
            return b2Var;
        }
        v11.r("messageHandler");
        return null;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        v11.e(jobParameters, "params");
        oh.b(this.r, null, null, new b(jobParameters, this, null), 3, null);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        v11.e(jobParameters, "params");
        return false;
    }
}
