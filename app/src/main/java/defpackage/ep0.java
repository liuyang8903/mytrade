package defpackage;

import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ep0 implements fu2 {
    public static final b d = new b(null);
    private static final Set e = new LinkedHashSet();
    private static final Object f = new Object();
    private final un2 a;
    private final nv0 b;
    private final lv0 c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements nv0 {
        public static final a m = new a();

        a() {
            super(1);
        }

        @Override // defpackage.nv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g61 invoke(File file) {
            k61.e(file, "it");
            return i61.a(file);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        public final Set a() {
            return ep0.e;
        }

        public final Object b() {
            return ep0.f;
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends x91 implements lv0 {
        final /* synthetic */ File m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(File file) {
            super(0);
            this.m = file;
        }

        public final void a() {
            b bVar = ep0.d;
            Object b = bVar.b();
            File file = this.m;
            synchronized (b) {
                bVar.a().remove(file.getAbsolutePath());
                b83 b83Var = b83.a;
            }
        }

        @Override // defpackage.lv0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return b83.a;
        }
    }

    public ep0(un2 un2Var, nv0 nv0Var, lv0 lv0Var) {
        k61.e(un2Var, "serializer");
        k61.e(nv0Var, "coordinatorProducer");
        k61.e(lv0Var, "produceFile");
        this.a = un2Var;
        this.b = nv0Var;
        this.c = lv0Var;
    }

    @Override // defpackage.fu2
    public gu2 a() {
        File canonicalFile = ((File) this.c.invoke()).getCanonicalFile();
        synchronized (f) {
            String absolutePath = canonicalFile.getAbsolutePath();
            Set set = e;
            if (set.contains(absolutePath)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            k61.d(absolutePath, "path");
            set.add(absolutePath);
        }
        k61.d(canonicalFile, "file");
        return new fp0(canonicalFile, this.a, (g61) this.b.invoke(canonicalFile), new c(canonicalFile));
    }

    public /* synthetic */ ep0(un2 un2Var, nv0 nv0Var, lv0 lv0Var, int i, qc0 qc0Var) {
        this(un2Var, (i & 2) != 0 ? a.m : nv0Var, lv0Var);
    }
}
