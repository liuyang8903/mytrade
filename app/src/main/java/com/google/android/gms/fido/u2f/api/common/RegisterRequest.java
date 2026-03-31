package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import defpackage.pi2;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public class RegisterRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RegisterRequest> CREATOR = new g();
    private final int m;
    private final ProtocolVersion n;
    private final byte[] o;
    private final String p;

    RegisterRequest(int i, String str, byte[] bArr, String str2) {
        this.m = i;
        try {
            this.n = ProtocolVersion.d(str);
            this.o = bArr;
            this.p = str2;
        } catch (ProtocolVersion.a e) {
            throw new IllegalArgumentException(e);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequest)) {
            return false;
        }
        RegisterRequest registerRequest = (RegisterRequest) obj;
        if (!Arrays.equals(this.o, registerRequest.o) || this.n != registerRequest.n) {
            return false;
        }
        String str = this.p;
        if (str == null) {
            if (registerRequest.p != null) {
                return false;
            }
        } else if (!str.equals(registerRequest.p)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode = ((Arrays.hashCode(this.o) + 31) * 31) + this.n.hashCode();
        String str = this.p;
        return (hashCode * 31) + (str == null ? 0 : str.hashCode());
    }

    public String m0() {
        return this.p;
    }

    public byte[] n0() {
        return this.o;
    }

    public int o0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, o0());
        pi2.t(parcel, 2, this.n.toString(), false);
        pi2.f(parcel, 3, n0(), false);
        pi2.t(parcel, 4, m0(), false);
        pi2.b(parcel, a);
    }
}
