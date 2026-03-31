package net.metaquotes.channels;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.c40;
import defpackage.ci;
import defpackage.dg0;
import defpackage.gi;
import defpackage.k61;
import defpackage.l61;
import defpackage.nw2;
import defpackage.qc0;
import defpackage.s80;
import defpackage.uv2;
import defpackage.w90;
import defpackage.x90;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class PushJobService extends Hilt_PushJobService {
    public static final a s = new a(null);
    public c2 p;
    private final c40 q;
    private final w90 r;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final void a(Context context, Intent intent) {
            k61.e(context, "context");
            k61.e(intent, "intent");
            JobInfo.Builder overrideDeadline = new JobInfo.Builder(1, new ComponentName(context, (Class<?>) PushJobService.class)).setRequiredNetworkType(1).setMinimumLatency(0L).setOverrideDeadline(TimeUnit.SECONDS.toMillis(20L));
            PersistableBundle a = gi.a(intent.getExtras());
            a.putString("intent_action", intent.getAction());
            overrideDeadline.setExtras(a);
            Object systemService = context.getSystemService("jobscheduler");
            k61.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            ((JobScheduler) systemService).schedule(overrideDeadline.build());
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;
        final /* synthetic */ JobParameters p;
        final /* synthetic */ PushJobService q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(JobParameters jobParameters, PushJobService pushJobService, s80 s80Var) {
            super(2, s80Var);
            this.p = jobParameters;
            this.q = pushJobService;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return PushJobService.this.new b(this.p, this.q, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            try {
                if (i == 0) {
                    bf2.b(obj);
                    c2 d = PushJobService.this.d();
                    PersistableBundle extras = this.p.getExtras();
                    PushJobService pushJobService = this.q;
                    this.n = 1;
                    obj = d.d(extras, pushJobService, this);
                    if (obj == e) {
                        return e;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bf2.b(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    PushJobService.this.jobFinished(this.p, false);
                    return b83.a;
                }
            } catch (RuntimeException unused) {
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public PushJobService() {
        c40 b2 = uv2.b(null, 1, null);
        this.q = b2;
        this.r = x90.a(dg0.b().U(b2));
    }

    public final c2 d() {
        c2 c2Var = this.p;
        if (c2Var != null) {
            return c2Var;
        }
        k61.r("messageHandler");
        return null;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        k61.e(jobParameters, "params");
        ci.b(this.r, null, null, new b(jobParameters, this, null), 3, null);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        k61.e(jobParameters, "params");
        return false;
    }
}
