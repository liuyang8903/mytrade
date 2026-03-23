package defpackage;

import defpackage.ky1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ky1 {
    private final Map a;
    private final Map b;
    private final xo1 c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements fi0 {
        private static final xo1 d = new xo1() { // from class: jy1
            @Override // defpackage.xo1
            public final void a(Object obj, Object obj2) {
                ky1.a.b(obj, (yo1) obj2);
            }
        };
        private final Map a = new HashMap();
        private final Map b = new HashMap();
        private xo1 c = d;

        public static /* synthetic */ void b(Object obj, yo1 yo1Var) {
            throw new hi0("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public ky1 c() {
            return new ky1(new HashMap(this.a), new HashMap(this.b), this.c);
        }

        public a d(v40 v40Var) {
            v40Var.a(this);
            return this;
        }

        @Override // defpackage.fi0
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a a(Class cls, xo1 xo1Var) {
            this.a.put(cls, xo1Var);
            this.b.remove(cls);
            return this;
        }
    }

    ky1(Map map, Map map2, xo1 xo1Var) {
        this.a = map;
        this.b = map2;
        this.c = xo1Var;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new iy1(outputStream, this.a, this.b, this.c).q(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
