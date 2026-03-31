package defpackage;

import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import defpackage.vh3;
import defpackage.x60;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ok3 {
    public static final ok3 a = new ok3();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[vh3.c.values().length];
            try {
                iArr[vh3.c.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vh3.c.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vh3.c.o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[vh3.c.p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[vh3.c.q.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[vh3.c.r.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
            int[] iArr2 = new int[sb.values().length];
            try {
                iArr2[sb.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[sb.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
            int[] iArr3 = new int[yt1.values().length];
            try {
                iArr3[yt1.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[yt1.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[yt1.o.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[yt1.p.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[yt1.q.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            c = iArr3;
            int[] iArr4 = new int[j02.values().length];
            try {
                iArr4[j02.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[j02.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            d = iArr4;
        }
    }

    private ok3() {
    }

    public static final int a(sb sbVar) {
        k61.e(sbVar, "backoffPolicy");
        int i = a.b[sbVar.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        throw new yv1();
    }

    public static final Set b(byte[] bArr) {
        k61.e(bArr, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int readInt = objectInputStream.readInt();
                    for (int i = 0; i < readInt; i++) {
                        Uri parse = Uri.parse(objectInputStream.readUTF());
                        boolean readBoolean = objectInputStream.readBoolean();
                        k61.b(parse);
                        linkedHashSet.add(new x60.c(parse, readBoolean));
                    }
                    b83 b83Var = b83.a;
                    q10.a(objectInputStream, null);
                } finally {
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            b83 b83Var2 = b83.a;
            q10.a(byteArrayInputStream, null);
            return linkedHashSet;
        } finally {
        }
    }

    public static final byte[] c(nt1 nt1Var) {
        k61.e(nt1Var, "requestCompat");
        if (Build.VERSION.SDK_INT < 28) {
            return new byte[0];
        }
        NetworkRequest b = nt1Var.b();
        if (b == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] c = ot1.c(b);
                int[] b2 = ot1.b(b);
                objectOutputStream.writeInt(c.length);
                for (int i : c) {
                    objectOutputStream.writeInt(i);
                }
                objectOutputStream.writeInt(b2.length);
                for (int i2 : b2) {
                    objectOutputStream.writeInt(i2);
                }
                b83 b83Var = b83.a;
                q10.a(objectOutputStream, null);
                q10.a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                k61.d(byteArray, "toByteArray(...)");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static final sb d(int i) {
        if (i == 0) {
            return sb.m;
        }
        if (i == 1) {
            return sb.n;
        }
        throw new IllegalArgumentException("Could not convert " + i + " to BackoffPolicy");
    }

    public static final yt1 e(int i) {
        if (i == 0) {
            return yt1.m;
        }
        if (i == 1) {
            return yt1.n;
        }
        if (i == 2) {
            return yt1.o;
        }
        if (i == 3) {
            return yt1.p;
        }
        if (i == 4) {
            return yt1.q;
        }
        if (Build.VERSION.SDK_INT >= 30 && i == 5) {
            return yt1.r;
        }
        throw new IllegalArgumentException("Could not convert " + i + " to NetworkType");
    }

    public static final j02 f(int i) {
        if (i == 0) {
            return j02.m;
        }
        if (i == 1) {
            return j02.n;
        }
        throw new IllegalArgumentException("Could not convert " + i + " to OutOfQuotaPolicy");
    }

    public static final vh3.c g(int i) {
        if (i == 0) {
            return vh3.c.m;
        }
        if (i == 1) {
            return vh3.c.n;
        }
        if (i == 2) {
            return vh3.c.o;
        }
        if (i == 3) {
            return vh3.c.p;
        }
        if (i == 4) {
            return vh3.c.q;
        }
        if (i == 5) {
            return vh3.c.r;
        }
        throw new IllegalArgumentException("Could not convert " + i + " to State");
    }

    public static final int h(yt1 yt1Var) {
        k61.e(yt1Var, "networkType");
        int i = a.c[yt1Var.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        if (i == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && yt1Var == yt1.r) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + yt1Var + " to int");
    }

    public static final int i(j02 j02Var) {
        k61.e(j02Var, "policy");
        int i = a.d[j02Var.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        throw new yv1();
    }

    public static final byte[] j(Set set) {
        k61.e(set, "triggers");
        if (set.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    x60.c cVar = (x60.c) it.next();
                    objectOutputStream.writeUTF(cVar.a().toString());
                    objectOutputStream.writeBoolean(cVar.b());
                }
                b83 b83Var = b83.a;
                q10.a(objectOutputStream, null);
                q10.a(byteArrayOutputStream, null);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                k61.d(byteArray, "toByteArray(...)");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static final int k(vh3.c cVar) {
        k61.e(cVar, "state");
        switch (a.a[cVar.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new yv1();
        }
    }

    public static final nt1 l(byte[] bArr) {
        k61.e(bArr, "bytes");
        if (Build.VERSION.SDK_INT < 28 || bArr.length == 0) {
            return new nt1(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int readInt = objectInputStream.readInt();
                int[] iArr = new int[readInt];
                for (int i = 0; i < readInt; i++) {
                    iArr[i] = objectInputStream.readInt();
                }
                int readInt2 = objectInputStream.readInt();
                int[] iArr2 = new int[readInt2];
                for (int i2 = 0; i2 < readInt2; i2++) {
                    iArr2[i2] = objectInputStream.readInt();
                }
                nt1 b = jt1.a.b(iArr2, iArr);
                q10.a(objectInputStream, null);
                q10.a(byteArrayInputStream, null);
                return b;
            } finally {
            }
        } finally {
        }
    }
}
