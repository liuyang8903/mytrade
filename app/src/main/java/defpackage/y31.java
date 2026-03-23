package defpackage;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class y31 implements yo1, ww2 {
    private y31 a = null;
    private boolean b = true;
    private final JsonWriter c;
    private final Map d;
    private final Map e;
    private final xo1 f;
    private final boolean g;

    y31(Writer writer, Map map, Map map2, xo1 xo1Var, boolean z) {
        this.c = new JsonWriter(writer);
        this.d = map;
        this.e = map2;
        this.f = xo1Var;
        this.g = z;
    }

    private boolean o(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private y31 r(String str, Object obj) {
        t();
        this.c.name(str);
        if (obj != null) {
            return h(obj, false);
        }
        this.c.nullValue();
        return this;
    }

    private y31 s(String str, Object obj) {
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
        y31 y31Var = this.a;
        if (y31Var != null) {
            y31Var.t();
            this.a.b = false;
            this.a = null;
            this.c.endObject();
        }
    }

    @Override // defpackage.yo1
    public yo1 a(yl0 yl0Var, Object obj) {
        return l(yl0Var.b(), obj);
    }

    @Override // defpackage.yo1
    public yo1 d(yl0 yl0Var, int i) {
        return j(yl0Var.b(), i);
    }

    @Override // defpackage.yo1
    public yo1 e(yl0 yl0Var, long j) {
        return k(yl0Var.b(), j);
    }

    public y31 f(int i) {
        t();
        this.c.value(i);
        return this;
    }

    public y31 g(long j) {
        t();
        this.c.value(j);
        return this;
    }

    y31 h(Object obj, boolean z) {
        int i = 0;
        if (z && o(obj)) {
            throw new hi0(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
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
                        throw new hi0(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                    }
                }
                this.c.endObject();
                return this;
            }
            xo1 xo1Var = (xo1) this.d.get(obj.getClass());
            if (xo1Var != null) {
                return q(xo1Var, obj, z);
            }
            vw2 vw2Var = (vw2) this.e.get(obj.getClass());
            if (vw2Var != null) {
                vw2Var.a(obj, this);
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

    @Override // defpackage.ww2
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public y31 b(String str) {
        t();
        this.c.value(str);
        return this;
    }

    public y31 j(String str, int i) {
        t();
        this.c.name(str);
        return f(i);
    }

    public y31 k(String str, long j) {
        t();
        this.c.name(str);
        return g(j);
    }

    public y31 l(String str, Object obj) {
        return this.g ? s(str, obj) : r(str, obj);
    }

    @Override // defpackage.ww2
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public y31 c(boolean z) {
        t();
        this.c.value(z);
        return this;
    }

    public y31 n(byte[] bArr) {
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

    y31 q(xo1 xo1Var, Object obj, boolean z) {
        if (!z) {
            this.c.beginObject();
        }
        xo1Var.a(obj, this);
        if (!z) {
            this.c.endObject();
        }
        return this;
    }
}
