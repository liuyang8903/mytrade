package defpackage;

import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class q81 implements sk0 {
    private static final ww1 e = new ww1() { // from class: n81
        @Override // defpackage.ww1
        public final void a(Object obj, Object obj2) {
            q81.c(obj, (xw1) obj2);
        }
    };
    private static final na3 f = new na3() { // from class: o81
        @Override // defpackage.na3
        public final void a(Object obj, Object obj2) {
            ((oa3) obj2).b((String) obj);
        }
    };
    private static final na3 g = new na3() { // from class: p81
        @Override // defpackage.na3
        public final void a(Object obj, Object obj2) {
            ((oa3) obj2).c(((Boolean) obj).booleanValue());
        }
    };
    private static final b h = new b(null);
    private final Map a = new HashMap();
    private final Map b = new HashMap();
    private ww1 c = e;
    private boolean d = false;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements qb0 {
        a() {
        }

        @Override // defpackage.qb0
        public void a(Object obj, Writer writer) {
            s81 s81Var = new s81(writer, q81.this.a, q81.this.b, q81.this.c, q81.this.d);
            s81Var.h(obj, false);
            s81Var.p();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b implements na3 {
        private static final DateFormat a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // defpackage.na3
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, oa3 oa3Var) {
            oa3Var.b(a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public q81() {
        m(String.class, f);
        m(Boolean.class, g);
        m(Date.class, h);
    }

    public static /* synthetic */ void c(Object obj, xw1 xw1Var) {
        throw new uk0("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public qb0 i() {
        return new a();
    }

    public q81 j(t50 t50Var) {
        t50Var.a(this);
        return this;
    }

    public q81 k(boolean z) {
        this.d = z;
        return this;
    }

    @Override // defpackage.sk0
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public q81 a(Class cls, ww1 ww1Var) {
        this.a.put(cls, ww1Var);
        this.b.remove(cls);
        return this;
    }

    public q81 m(Class cls, na3 na3Var) {
        this.b.put(cls, na3Var);
        this.a.remove(cls);
        return this;
    }
}
