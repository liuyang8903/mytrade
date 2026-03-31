package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.w54;
import defpackage.x42;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public class RegisteredKey extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RegisteredKey> CREATOR = new w54();
    private final KeyHandle m;
    private final String n;
    String o;

    public RegisteredKey(KeyHandle keyHandle, String str, String str2) {
        this.m = (KeyHandle) x42.l(keyHandle);
        this.o = str;
        this.n = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisteredKey)) {
            return false;
        }
        RegisteredKey registeredKey = (RegisteredKey) obj;
        String str = this.o;
        if (str == null) {
            if (registeredKey.o != null) {
                return false;
            }
        } else if (!str.equals(registeredKey.o)) {
            return false;
        }
        if (!this.m.equals(registeredKey.m)) {
            return false;
        }
        String str2 = this.n;
        if (str2 == null) {
            if (registeredKey.n != null) {
                return false;
            }
        } else if (!str2.equals(registeredKey.n)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.o;
        int hashCode = (((str == null ? 0 : str.hashCode()) + 31) * 31) + this.m.hashCode();
        String str2 = this.n;
        return (hashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public String m0() {
        return this.n;
    }

    public String n0() {
        return this.o;
    }

    public KeyHandle o0() {
        return this.m;
    }

    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("keyHandle", Base64.encodeToString(this.m.m0(), 11));
            if (this.m.n0() != ProtocolVersion.UNKNOWN) {
                jSONObject.put("version", this.m.n0().toString());
            }
            if (this.m.o0() != null) {
                jSONObject.put("transports", this.m.o0().toString());
            }
            String str = this.o;
            if (str != null) {
                jSONObject.put("challenge", str);
            }
            String str2 = this.n;
            if (str2 != null) {
                jSONObject.put("appId", str2);
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.r(parcel, 2, o0(), i, false);
        pi2.t(parcel, 3, n0(), false);
        pi2.t(parcel, 4, m0(), false);
        pi2.b(parcel, a);
    }
}
