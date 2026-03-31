package defpackage;

import defpackage.f90;
import defpackage.vm0;
import java.io.Closeable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class vm0 extends m90 implements Closeable, AutoCloseable {
    public static final a o = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends i {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final vm0 d(f90.b bVar) {
            if (bVar instanceof vm0) {
                return (vm0) bVar;
            }
            return null;
        }

        private a() {
            super(m90.n, new nv0() { // from class: um0
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    vm0 d;
                    d = vm0.a.d((f90.b) obj);
                    return d;
                }
            });
        }
    }

    public abstract Executor s0();
}
