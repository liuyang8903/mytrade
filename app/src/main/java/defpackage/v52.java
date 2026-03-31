package defpackage;

import defpackage.bx0;
import defpackage.pg3;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class v52 extends bx0 implements ek1 {
    private static final v52 DEFAULT_INSTANCE;
    private static volatile l12 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private fh1 preferences_ = fh1.k();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends bx0.a implements ek1 {
        /* synthetic */ a(u52 u52Var) {
            this();
        }

        public a u(String str, x52 x52Var) {
            str.getClass();
            x52Var.getClass();
            p();
            ((v52) this.n).Q().put(str, x52Var);
            return this;
        }

        private a() {
            super(v52.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b {
        static final eh1 a = eh1.d(pg3.b.w, "", pg3.b.y, x52.Z());
    }

    static {
        v52 v52Var = new v52();
        DEFAULT_INSTANCE = v52Var;
        bx0.L(v52.class, v52Var);
    }

    private v52() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map Q() {
        return S();
    }

    private fh1 S() {
        if (!this.preferences_.p()) {
            this.preferences_ = this.preferences_.s();
        }
        return this.preferences_;
    }

    private fh1 T() {
        return this.preferences_;
    }

    public static a U() {
        return (a) DEFAULT_INSTANCE.p();
    }

    public static v52 V(InputStream inputStream) {
        return (v52) bx0.J(DEFAULT_INSTANCE, inputStream);
    }

    public Map R() {
        return Collections.unmodifiableMap(T());
    }

    @Override // defpackage.bx0
    protected final Object s(bx0.d dVar, Object obj, Object obj2) {
        l12 l12Var;
        u52 u52Var = null;
        switch (u52.a[dVar.ordinal()]) {
            case 1:
                return new v52();
            case 2:
                return new a(u52Var);
            case 3:
                return bx0.H(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                l12 l12Var2 = PARSER;
                if (l12Var2 != null) {
                    return l12Var2;
                }
                synchronized (v52.class) {
                    try {
                        l12Var = PARSER;
                        if (l12Var == null) {
                            l12Var = new bx0.b(DEFAULT_INSTANCE);
                            PARSER = l12Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return l12Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
