package defpackage;

import defpackage.p72;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class t72 implements xw1 {
    private static final Charset f = Charset.forName("UTF-8");
    private static final uo0 g = uo0.a("key").b(u8.b().c(1).a()).a();
    private static final uo0 h = uo0.a("value").b(u8.b().c(2).a()).a();
    private static final ww1 i = new ww1() { // from class: s72
        @Override // defpackage.ww1
        public final void a(Object obj, Object obj2) {
            t72.b((Map.Entry) obj, (xw1) obj2);
        }
    };
    private OutputStream a;
    private final Map b;
    private final Map c;
    private final ww1 d;
    private final w72 e = new w72(this);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p72.a.values().length];
            a = iArr;
            try {
                iArr[p72.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[p72.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[p72.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    t72(OutputStream outputStream, Map map, Map map2, ww1 ww1Var) {
        this.a = outputStream;
        this.b = map;
        this.c = map2;
        this.d = ww1Var;
    }

    public static /* synthetic */ void b(Map.Entry entry, xw1 xw1Var) {
        xw1Var.a(g, entry.getKey());
        xw1Var.a(h, entry.getValue());
    }

    private static ByteBuffer m(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private long n(ww1 ww1Var, Object obj) {
        eb1 eb1Var = new eb1();
        try {
            OutputStream outputStream = this.a;
            this.a = eb1Var;
            try {
                ww1Var.a(obj, this);
                this.a = outputStream;
                long b = eb1Var.b();
                eb1Var.close();
                return b;
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                eb1Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private t72 o(ww1 ww1Var, uo0 uo0Var, Object obj, boolean z) {
        long n = n(ww1Var, obj);
        if (z && n == 0) {
            return this;
        }
        t((s(uo0Var) << 3) | 2);
        u(n);
        ww1Var.a(obj, this);
        return this;
    }

    private t72 p(na3 na3Var, uo0 uo0Var, Object obj, boolean z) {
        this.e.d(uo0Var, z);
        na3Var.a(obj, this.e);
        return this;
    }

    private static p72 r(uo0 uo0Var) {
        p72 p72Var = (p72) uo0Var.c(p72.class);
        if (p72Var != null) {
            return p72Var;
        }
        throw new uk0("Field has no @Protobuf config");
    }

    private static int s(uo0 uo0Var) {
        p72 p72Var = (p72) uo0Var.c(p72.class);
        if (p72Var != null) {
            return p72Var.tag();
        }
        throw new uk0("Field has no @Protobuf config");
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

    @Override // defpackage.xw1
    public xw1 a(uo0 uo0Var, Object obj) {
        return g(uo0Var, obj, true);
    }

    xw1 c(uo0 uo0Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return this;
        }
        t((s(uo0Var) << 3) | 1);
        this.a.write(m(8).putDouble(d).array());
        return this;
    }

    xw1 f(uo0 uo0Var, float f2, boolean z) {
        if (z && f2 == 0.0f) {
            return this;
        }
        t((s(uo0Var) << 3) | 5);
        this.a.write(m(4).putFloat(f2).array());
        return this;
    }

    xw1 g(uo0 uo0Var, Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z || charSequence.length() != 0) {
                    t((s(uo0Var) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f);
                    t(bytes.length);
                    this.a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    g(uo0Var, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    o(i, uo0Var, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return c(uo0Var, ((Double) obj).doubleValue(), z);
                }
                if (obj instanceof Float) {
                    return f(uo0Var, ((Float) obj).floatValue(), z);
                }
                if (obj instanceof Number) {
                    return k(uo0Var, ((Number) obj).longValue(), z);
                }
                if (obj instanceof Boolean) {
                    return l(uo0Var, ((Boolean) obj).booleanValue(), z);
                }
                if (!(obj instanceof byte[])) {
                    ww1 ww1Var = (ww1) this.b.get(obj.getClass());
                    if (ww1Var != null) {
                        return o(ww1Var, uo0Var, obj, z);
                    }
                    na3 na3Var = (na3) this.c.get(obj.getClass());
                    return na3Var != null ? p(na3Var, uo0Var, obj, z) : obj instanceof n72 ? d(uo0Var, ((n72) obj).a()) : obj instanceof Enum ? d(uo0Var, ((Enum) obj).ordinal()) : o(this.d, uo0Var, obj, z);
                }
                byte[] bArr = (byte[]) obj;
                if (!z || bArr.length != 0) {
                    t((s(uo0Var) << 3) | 2);
                    t(bArr.length);
                    this.a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // defpackage.xw1
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public t72 d(uo0 uo0Var, int i2) {
        return i(uo0Var, i2, true);
    }

    t72 i(uo0 uo0Var, int i2, boolean z) {
        if (!z || i2 != 0) {
            p72 r = r(uo0Var);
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

    @Override // defpackage.xw1
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public t72 e(uo0 uo0Var, long j) {
        return k(uo0Var, j, true);
    }

    t72 k(uo0 uo0Var, long j, boolean z) {
        if (!z || j != 0) {
            p72 r = r(uo0Var);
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

    t72 l(uo0 uo0Var, boolean z, boolean z2) {
        return i(uo0Var, z ? 1 : 0, z2);
    }

    t72 q(Object obj) {
        if (obj == null) {
            return this;
        }
        ww1 ww1Var = (ww1) this.b.get(obj.getClass());
        if (ww1Var != null) {
            ww1Var.a(obj, this);
            return this;
        }
        throw new uk0("No encoder for " + obj.getClass());
    }
}
