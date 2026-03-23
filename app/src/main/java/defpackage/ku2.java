package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ku2 {
    private static final String a;
    private static final long b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements cs0 {
        int q;
        /* synthetic */ Object r;
        /* synthetic */ long s;

        a(n70 n70Var) {
            super(4, n70Var);
        }

        public final Object B(wn0 wn0Var, Throwable th, long j, n70 n70Var) {
            a aVar = new a(n70Var);
            aVar.r = th;
            aVar.s = j;
            return aVar.x(qu2.a);
        }

        @Override // defpackage.cs0
        public /* bridge */ /* synthetic */ Object m(Object obj, Object obj2, Object obj3, Object obj4) {
            return B((wn0) obj, (Throwable) obj2, ((Number) obj3).longValue(), (n70) obj4);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                Throwable th = (Throwable) this.r;
                long j = this.s;
                e91.e().d(ku2.a, "Cannot check for unfinished work", th);
                long min = Math.min(j * 30000, ku2.b);
                this.q = 1;
                if (bc0.b(min, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return ig.a(true);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;
        /* synthetic */ boolean r;
        final /* synthetic */ Context s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, n70 n70Var) {
            super(2, n70Var);
            this.s = context;
        }

        public final Object B(boolean z, n70 n70Var) {
            return ((b) s(Boolean.valueOf(z), n70Var)).x(qu2.a);
        }

        @Override // defpackage.zr0
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2) {
            return B(((Boolean) obj).booleanValue(), (n70) obj2);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            b bVar = new b(this.s, n70Var);
            bVar.r = ((Boolean) obj).booleanValue();
            return bVar;
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            w11.c();
            if (this.q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g52.b(obj);
            ls1.c(this.s, RescheduleReceiver.class, this.r);
            return qu2.a;
        }
    }

    static {
        String i = e91.i("UnfinishedWorkListener");
        v11.d(i, "tagWithPrefix(\"UnfinishedWorkListener\")");
        a = i;
        b = TimeUnit.HOURS.toMillis(1L);
    }

    public static final void c(l80 l80Var, Context context, androidx.work.a aVar, WorkDatabase workDatabase) {
        v11.e(l80Var, "<this>");
        v11.e(context, "appContext");
        v11.e(aVar, "configuration");
        v11.e(workDatabase, "db");
        if (ix1.b(context, aVar)) {
            bo0.x(bo0.C(bo0.k(bo0.i(bo0.F(workDatabase.K().e(), new a(null)))), new b(context, null)), l80Var);
        }
    }
}
