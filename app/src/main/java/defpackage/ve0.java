package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ve0 extends f20 {
    private final String f;
    private final long g;
    private final byte[] h;

    public ve0(String str, long j, byte[] bArr) {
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
            ve0 ve0Var = (ve0) obj;
            if (this.g == ve0Var.g && Objects.equals(this.f, ve0Var.f) && Arrays.equals(this.h, ve0Var.h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Objects.hash(this.f, Long.valueOf(this.g)) * 31) + Arrays.hashCode(this.h);
    }
}
