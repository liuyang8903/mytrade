package defpackage;

import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class w31 implements fi0 {
    private static final xo1 e = new xo1() { // from class: t31
        @Override // defpackage.xo1
        public final void a(Object obj, Object obj2) {
            w31.c(obj, (yo1) obj2);
        }
    };
    private static final vw2 f = new vw2() { // from class: u31
        @Override // defpackage.vw2
        public final void a(Object obj, Object obj2) {
            ((ww2) obj2).b((String) obj);
        }
    };
    private static final vw2 g = new vw2() { // from class: v31
        @Override // defpackage.vw2
        public final void a(Object obj, Object obj2) {
            ((ww2) obj2).c(((Boolean) obj).booleanValue());
        }
    };
    private static final b h = new b(null);
    private final Map a = new HashMap();
    private final Map b = new HashMap();
    private xo1 c = e;
    private boolean d = false;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements z90 {
        a() {
        }

        @Override // defpackage.z90
        public void a(Object obj, Writer writer) {
            y31 y31Var = new y31(writer, w31.this.a, w31.this.b, w31.this.c, w31.this.d);
            y31Var.h(obj, false);
            y31Var.p();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class b implements vw2 {
        private static final DateFormat a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // defpackage.vw2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, ww2 ww2Var) {
            ww2Var.b(a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public w31() {
        m(String.class, f);
        m(Boolean.class, g);
        m(Date.class, h);
    }

    public static /* synthetic */ void c(Object obj, yo1 yo1Var) {
        throw new hi0("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public z90 i() {
        return new a();
    }

    public w31 j(v40 v40Var) {
        v40Var.a(this);
        return this;
    }

    public w31 k(boolean z) {
        this.d = z;
        return this;
    }

    @Override // defpackage.fi0
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public w31 a(Class cls, xo1 xo1Var) {
        this.a.put(cls, xo1Var);
        this.b.remove(cls);
        return this;
    }

    public w31 m(Class cls, vw2 vw2Var) {
        this.b.put(cls, vw2Var);
        this.a.remove(cls);
        return this;
    }
}
