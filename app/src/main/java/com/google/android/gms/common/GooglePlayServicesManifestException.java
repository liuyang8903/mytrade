package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@KeepName
/* loaded from: classes.dex */
public abstract class GooglePlayServicesManifestException extends IllegalStateException {
    private final int m;

    public GooglePlayServicesManifestException(int i, String str) {
        super(str);
        this.m = i;
    }
}
