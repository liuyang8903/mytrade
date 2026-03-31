package defpackage;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class s81 implements xw1, oa3 {
    private s81 a = null;
    private boolean b = true;
    private final JsonWriter c;
    private final Map d;
    private final Map e;
    private final ww1 f;
    private final boolean g;

    s81(Writer writer, Map map, Map map2, ww1 ww1Var, boolean z) {
        this.c = new JsonWriter(writer);
        this.d = map;
        this.e = map2;
        this.f = ww1Var;
        this.g = z;
    }

    private boolean o(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private s81 r(String str, Object obj) {
        t();
        this.c.name(str);
        if (obj != null) {
            return h(obj, false);
        }
        this.c.nullValue();
        return this;
    }

    private s81 s(String str, Object obj) {
        if (obj == null) {
            return this;
        }
        t();
        this.c.name(str);
        return h(obj, false);
    }

    private void t() {
        if (!this.b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        s81 s81Var = this.a;
        if (s81Var != null) {
            s81Var.t();
            this.a.b = false;
            this.a = null;
            this.c.endObject();
        }
    }

    @Override // defpackage.xw1
    public xw1 a(uo0 uo0Var, Object obj) {
        return l(uo0Var.b(), obj);
    }

    @Override // defpackage.xw1
    public xw1 d(uo0 uo0Var, int i) {
        return j(uo0Var.b(), i);
    }

    @Override // defpackage.xw1
    public xw1 e(uo0 uo0Var, long j) {
        return k(uo0Var.b(), j);
    }

    public s81 f(int i) {
        t();
        this.c.value(i);
        return this;
    }

    public s81 g(long j) {
        t();
        this.c.value(j);
        return this;
    }

    s81 h(Object obj, boolean z) {
        int i = 0;
        if (z && o(obj)) {
            throw new uk0(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.c.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    h(it.next(), false);
                }
                this.c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        l((String) key, entry.getValue());
                    } catch (ClassCastException e) {
                        throw new uk0(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.c.endObject();
                return this;
            }
            ww1 ww1Var = (ww1) this.d.get(obj.getClass());
            if (ww1Var != null) {
                return q(ww1Var, obj, z);
            }
            na3 na3Var = (na3) this.e.get(obj.getClass());
            if (na3Var != null) {
                na3Var.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return q(this.f, obj, z);
            }
            b(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return n((byte[]) obj);
        }
        this.c.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i < length) {
                this.c.value(r6[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                g(jArr[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                this.c.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                this.c.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                h(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                h(obj2, false);
            }
        }
        this.c.endArray();
        return this;
    }

    @Override // defpackage.oa3
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public s81 b(String str) {
        t();
        this.c.value(str);
        return this;
    }

    public s81 j(String str, int i) {
        t();
        this.c.name(str);
        return f(i);
    }

    public s81 k(String str, long j) {
        t();
        this.c.name(str);
        return g(j);
    }

    public s81 l(String str, Object obj) {
        return this.g ? s(str, obj) : r(str, obj);
    }

    @Override // defpackage.oa3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public s81 c(boolean z) {
        t();
        this.c.value(z);
        return this;
    }

    public s81 n(byte[] bArr) {
        t();
        if (bArr == null) {
            this.c.nullValue();
            return this;
        }
        this.c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    void p() {
        t();
        this.c.flush();
    }

    s81 q(ww1 ww1Var, Object obj, boolean z) {
        if (!z) {
            this.c.beginObject();
        }
        ww1Var.a(obj, this);
        if (!z) {
            this.c.endObject();
        }
        return this;
    }
}
