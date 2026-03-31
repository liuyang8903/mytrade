package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class u73 {
    private static final String a;
    private static final long b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements ew0 {
        int n;
        /* synthetic */ Object o;
        /* synthetic */ long p;

        a(s80 s80Var) {
            super(4, s80Var);
        }

        @Override // defpackage.ew0
        public /* bridge */ /* synthetic */ Object h(Object obj, Object obj2, Object obj3, Object obj4) {
            return o((or0) obj, (Throwable) obj2, ((Number) obj3).longValue(), (s80) obj4);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                Throwable th = (Throwable) this.o;
                long j = this.p;
                ge1.e().d(u73.a, "Cannot check for unfinished work", th);
                long min = Math.min(j * 30000, u73.b);
                this.n = 1;
                if (zd0.b(min, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return qg.a(true);
        }

        public final Object o(or0 or0Var, Throwable th, long j, s80 s80Var) {
            a aVar = new a(s80Var);
            aVar.o = th;
            aVar.p = j;
            return aVar.invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;
        /* synthetic */ boolean o;
        final /* synthetic */ Context p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, s80 s80Var) {
            super(2, s80Var);
            this.p = context;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            b bVar = new b(this.p, s80Var);
            bVar.o = ((Boolean) obj).booleanValue();
            return bVar;
        }

        @Override // defpackage.bw0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return o(((Boolean) obj).booleanValue(), (s80) obj2);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            l02.c(this.p, RescheduleReceiver.class, this.o);
            return b83.a;
        }

        public final Object o(boolean z, s80 s80Var) {
            return ((b) create(Boolean.valueOf(z), s80Var)).invokeSuspend(b83.a);
        }
    }

    static {
        String i = ge1.i("UnfinishedWorkListener");
        k61.d(i, "tagWithPrefix(...)");
        a = i;
        b = TimeUnit.HOURS.toMillis(1L);
    }

    public static final void c(w90 w90Var, Context context, androidx.work.a aVar, WorkDatabase workDatabase) {
        k61.e(w90Var, "<this>");
        k61.e(context, "appContext");
        k61.e(aVar, "configuration");
        k61.e(workDatabase, "db");
        if (m62.b(context, aVar)) {
            tr0.z(tr0.E(tr0.k(tr0.i(tr0.H(workDatabase.W().e(), new a(null)))), new b(context, null)), w90Var);
        }
    }
}
