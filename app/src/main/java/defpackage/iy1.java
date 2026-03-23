package defpackage;

import defpackage.gy1;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class iy1 implements yo1 {
    private static final Charset f = Charset.forName("UTF-8");
    private static final yl0 g = yl0.a("key").b(x8.b().c(1).a()).a();
    private static final yl0 h = yl0.a("value").b(x8.b().c(2).a()).a();
    private static final xo1 i = new xo1() { // from class: hy1
        @Override // defpackage.xo1
        public final void a(Object obj, Object obj2) {
            iy1.b((Map.Entry) obj, (yo1) obj2);
        }
    };
    private OutputStream a;
    private final Map b;
    private final Map c;
    private final xo1 d;
    private final ly1 e = new ly1(this);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[gy1.a.values().length];
            a = iArr;
            try {
                iArr[gy1.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[gy1.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[gy1.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    iy1(OutputStream outputStream, Map map, Map map2, xo1 xo1Var) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = xo1Var;
    }

    public static /* synthetic */ void b(Map.Entry entry, yo1 yo1Var) {
        yo1Var.a(g, entry.getKey());
        yo1Var.a(h, entry.getValue());
    }

    private static ByteBuffer m(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private long n(xo1 xo1Var, Object obj) {
        f61 f61Var = new f61();
        try {
            OutputStream outputStream = this.a;
            this.a = f61Var;
            try {
                xo1Var.a(obj, this);
                this.a = outputStream;
                long a2 = f61Var.a();
                f61Var.close();
                return a2;
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                f61Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private iy1 o(xo1 xo1Var, yl0 yl0Var, Object obj, boolean z) {
        long n = n(xo1Var, obj);
        if (z && n == 0) {
            return this;
        }
        t((s(yl0Var) << 3) | 2);
        u(n);
        xo1Var.a(obj, this);
        return this;
    }

    private iy1 p(vw2 vw2Var, yl0 yl0Var, Object obj, boolean z) {
        this.e.d(yl0Var, z);
        vw2Var.a(obj, this.e);
        return this;
    }

    private static gy1 r(yl0 yl0Var) {
        gy1 gy1Var = (gy1) yl0Var.c(gy1.class);
        if (gy1Var != null) {
            return gy1Var;
        }
        throw new hi0("Field has no @Protobuf config");
    }

    private static int s(yl0 yl0Var) {
        gy1 gy1Var = (gy1) yl0Var.c(gy1.class);
        if (gy1Var != null) {
            return gy1Var.tag();
        }
        throw new hi0("Field has no @Protobuf config");
    }

    private void t(int i2) {
        while ((i2 & (-128)) != 0) {
            this.a.write((i2 & 127) | ChatMessage.IS_IMAGE);
            i2 >>>= 7;
        }
        this.a.write(i2 & 127);
    }

    private void u(long j) {
        while (((-128) & j) != 0) {
            this.a.write((((int) j) & 127) | ChatMessage.IS_IMAGE);
            j >>>= 7;
        }
        this.a.write(((int) j) & 127);
    }

    @Override // defpackage.yo1
    public yo1 a(yl0 yl0Var, Object obj) {
        return g(yl0Var, obj, true);
    }

    yo1 c(yl0 yl0Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return this;
        }
        t((s(yl0Var) << 3) | 1);
        this.a.write(m(8).putDouble(d).array());
        return this;
    }

    yo1 f(yl0 yl0Var, float f2, boolean z) {
        if (z && f2 == 0.0f) {
            return this;
        }
        t((s(yl0Var) << 3) | 5);
        this.a.write(m(4).putFloat(f2).array());
        return this;
    }

    yo1 g(yl0 yl0Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    t((s(yl0Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f);
                    t(bytes.length);
                    this.a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    g(yl0Var, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    o(i, yl0Var, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return c(yl0Var, ((Double) obj).doubleValue(), z);
                }
                if (obj instanceof Float) {
                    return f(yl0Var, ((Float) obj).floatValue(), z);
                }
                if (obj instanceof Number) {
                    return k(yl0Var, ((Number) obj).longValue(), z);
                }
                if (obj instanceof Boolean) {
                    return l(yl0Var, ((Boolean) obj).booleanValue(), z);
                }
                if (!(obj instanceof byte[])) {
                    xo1 xo1Var = (xo1) this.b.get(obj.getClass());
                    if (xo1Var != null) {
                        return o(xo1Var, yl0Var, obj, z);
                    }
                    vw2 vw2Var = (vw2) this.c.get(obj.getClass());
                    return vw2Var != null ? p(vw2Var, yl0Var, obj, z) : obj instanceof fy1 ? d(yl0Var, ((fy1) obj).a()) : obj instanceof Enum ? d(yl0Var, ((Enum) obj).ordinal()) : o(this.d, yl0Var, obj, z);
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    t((s(yl0Var) << 3) | 2);
                    t(bArr.length);
                    this.a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // defpackage.yo1
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public iy1 d(yl0 yl0Var, int i2) {
        return i(yl0Var, i2, true);
    }

    iy1 i(yl0 yl0Var, int i2, boolean z) {
        if (!z || i2 != 0) {
            gy1 r = r(yl0Var);
            int i3 = a.a[r.intEncoding().ordinal()];
            if (i3 == 1) {
                t(r.tag() << 3);
                t(i2);
                return this;
            }
            if (i3 == 2) {
                t(r.tag() << 3);
                t((i2 << 1) ^ (i2 >> 31));
                return this;
            }
            if (i3 == 3) {
                t((r.tag() << 3) | 5);
                this.a.write(m(4).putInt(i2).array());
                return this;
            }
        }
        return this;
    }

    @Override // defpackage.yo1
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public iy1 e(yl0 yl0Var, long j) {
        return k(yl0Var, j, true);
    }

    iy1 k(yl0 yl0Var, long j, boolean z) {
        if (!z || j != 0) {
            gy1 r = r(yl0Var);
            int i2 = a.a[r.intEncoding().ordinal()];
            if (i2 == 1) {
                t(r.tag() << 3);
                u(j);
                return this;
            }
            if (i2 == 2) {
                t(r.tag() << 3);
                u((j >> 63) ^ (j << 1));
                return this;
            }
            if (i2 == 3) {
                t((r.tag() << 3) | 1);
                this.a.write(m(8).putLong(j).array());
                return this;
            }
        }
        return this;
    }

    iy1 l(yl0 yl0Var, boolean z, boolean z2) {
        return i(yl0Var, z ? 1 : 0, z2);
    }

    iy1 q(Object obj) {
        if (obj == null) {
            return this;
        }
        xo1 xo1Var = (xo1) this.b.get(obj.getClass());
        if (xo1Var != null) {
            xo1Var.a(obj, this);
            return this;
        }
        throw new hi0("No encoder for " + obj.getClass());
    }
}
