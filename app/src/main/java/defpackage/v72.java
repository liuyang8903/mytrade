package defpackage;

import defpackage.v72;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class v72 {
    private final Map a;
    private final Map b;
    private final ww1 c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements sk0 {
        private static final ww1 d = new ww1() { // from class: u72
            @Override // defpackage.ww1
            public final void a(Object obj, Object obj2) {
                v72.a.b(obj, (xw1) obj2);
            }
        };
        private final Map a = new HashMap();
        private final Map b = new HashMap();
        private ww1 c = d;

        public static /* synthetic */ void b(Object obj, xw1 xw1Var) {
            throw new uk0("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public v72 c() {
            return new v72(new HashMap(this.a), new HashMap(this.b), this.c);
        }

        public a d(t50 t50Var) {
            t50Var.a(this);
            return this;
        }

        @Override // defpackage.sk0
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a a(Class cls, ww1 ww1Var) {
            this.a.put(cls, ww1Var);
            this.b.remove(cls);
            return this;
        }
    }

    v72(Map map, Map map2, ww1 ww1Var) {
        this.a = map;
        this.b = map2;
        this.c = ww1Var;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new t72(outputStream, this.a, this.b, this.c).q(obj);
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
