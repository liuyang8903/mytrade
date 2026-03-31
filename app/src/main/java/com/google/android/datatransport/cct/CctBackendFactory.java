package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import defpackage.ia0;
import defpackage.lb;
import defpackage.o43;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Keep
/* loaded from: classes.dex */
public class CctBackendFactory implements lb {
    @Override // defpackage.lb
    public o43 create(ia0 ia0Var) {
        return new d(ia0Var.b(), ia0Var.e(), ia0Var.d());
    }
}
