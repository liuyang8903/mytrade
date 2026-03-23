package defpackage;

import defpackage.zr2;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class db extends zr2 {
    private final String a;
    private final byte[] b;
    private final ax1 c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends zr2.a {
        private String a;
        private byte[] b;
        private ax1 c;

        b() {
        }

        @Override // zr2.a
        public zr2 a() {
            String str = "";
            if (this.a == null) {
                str = " backendName";
            }
            if (this.c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new db(this.a, this.b, this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // zr2.a
        public zr2.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.a = str;
            return this;
        }

        @Override // zr2.a
        public zr2.a c(byte[] bArr) {
            this.b = bArr;
            return this;
        }

        @Override // zr2.a
        public zr2.a d(ax1 ax1Var) {
            if (ax1Var == null) {
                throw new NullPointerException("Null priority");
            }
            this.c = ax1Var;
            return this;
        }
    }

    @Override // defpackage.zr2
    public String b() {
        return this.a;
    }

    @Override // defpackage.zr2
    public byte[] c() {
        return this.b;
    }

    @Override // defpackage.zr2
    public ax1 d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zr2) {
            zr2 zr2Var = (zr2) obj;
            if (this.a.equals(zr2Var.b())) {
                if (Arrays.equals(this.b, zr2Var instanceof db ? ((db) zr2Var).b : zr2Var.c()) && this.c.equals(zr2Var.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    private db(String str, byte[] bArr, ax1 ax1Var) {
        this.a = str;
        this.b = bArr;
        this.c = ax1Var;
    }
}
