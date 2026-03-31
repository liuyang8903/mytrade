package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import defpackage.am1;
import defpackage.b10;
import defpackage.bj3;
import defpackage.d52;
import defpackage.ev0;
import defpackage.he2;
import defpackage.hw2;
import defpackage.ji3;
import defpackage.k61;
import defpackage.kk3;
import defpackage.l10;
import defpackage.le0;
import defpackage.li3;
import defpackage.mf2;
import defpackage.qc0;
import defpackage.qi3;
import defpackage.qx2;
import defpackage.rl1;
import defpackage.sf2;
import defpackage.sl1;
import defpackage.tl1;
import defpackage.ul1;
import defpackage.vl1;
import defpackage.wl1;
import defpackage.xl1;
import defpackage.yl1;
import defpackage.zl1;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class WorkDatabase extends sf2 {
    public static final a n = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final hw2 c(Context context, hw2.b bVar) {
            k61.e(bVar, "configuration");
            hw2.b.a a = hw2.b.f.a(context);
            a.d(bVar.b).c(bVar.c).e(true).a(true);
            return new ev0().a(a.b());
        }

        public final WorkDatabase b(final Context context, Executor executor, l10 l10Var, boolean z) {
            k61.e(context, "context");
            k61.e(executor, "queryExecutor");
            k61.e(l10Var, "clock");
            return (WorkDatabase) (z ? mf2.b(context, WorkDatabase.class).c() : mf2.a(context, WorkDatabase.class, "androidx.work.workdb").f(new hw2.c() { // from class: wg3
                @Override // hw2.c
                public final hw2 a(hw2.b bVar) {
                    hw2 c;
                    c = WorkDatabase.a.c(context, bVar);
                    return c;
                }
            })).g(executor).a(new b10(l10Var)).b(vl1.c).b(new he2(context, 2, 3)).b(wl1.c).b(xl1.c).b(new he2(context, 5, 6)).b(yl1.c).b(zl1.c).b(am1.c).b(new ji3(context)).b(new he2(context, 10, 11)).b(rl1.c).b(sl1.c).b(tl1.c).b(ul1.c).b(new he2(context, 21, 22)).e(true).d();
        }

        private a() {
        }
    }

    public abstract le0 R();

    public abstract d52 S();

    public abstract qx2 T();

    public abstract li3 U();

    public abstract qi3 V();

    public abstract bj3 W();

    public abstract kk3 X();
}
