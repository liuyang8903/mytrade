package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class bh0 extends f30 {
    private final String f;
    private final long g;
    private final byte[] h;

    public bh0(String str, long j, byte[] bArr) {
        this.f = str;
        this.g = j;
        this.h = bArr;
    }

    public long a() {
        return this.g;
    }

    public byte[] b() {
        return this.h;
    }

    public String c() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            bh0 bh0Var = (bh0) obj;
            if (this.g == bh0Var.g && Objects.equals(this.f, bh0Var.f) && Arrays.equals(this.h, bh0Var.h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Objects.hash(this.f, Long.valueOf(this.g)) * 31) + Arrays.hashCode(this.h);
    }
}
