package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ni0 {
    private final int a;
    private final int b;
    private final byte[] c;

    public ni0(int i, int i2, byte[] bArr) {
        this.a = i;
        this.b = i2;
        this.c = bArr;
    }

    public byte[] a() {
        return this.c;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ni0 ni0Var = (ni0) obj;
            if (this.a == ni0Var.a && this.b == ni0Var.b && Arrays.equals(this.c, ni0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b)) * 31) + Arrays.hashCode(this.c);
    }
}
