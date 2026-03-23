package defpackage;

import defpackage.z70;
import java.io.Closeable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class gk0 extends c80 implements Closeable {
    public static final a o = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends i {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: gk0$a$a, reason: collision with other inner class name */
        static final class C0101a extends z41 implements lr0 {
            public static final C0101a n = new C0101a();

            C0101a() {
                super(1);
            }

            @Override // defpackage.lr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final gk0 g(z70.b bVar) {
                if (bVar instanceof gk0) {
                    return (gk0) bVar;
                }
                return null;
            }
        }

        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
            super(c80.n, C0101a.n);
        }
    }

    public abstract Executor j0();
}
