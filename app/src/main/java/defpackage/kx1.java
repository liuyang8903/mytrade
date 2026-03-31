package defpackage;

import android.os.Bundle;
import net.metaquotes.metatrader4.types.ObjectInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class kx1 extends m71 {
    public kx1(ObjectInfo objectInfo) {
        super(new Bundle());
        if (objectInfo != null) {
            this.d.putSerializable("OBJECT_INFO", objectInfo);
        }
    }

    public ObjectInfo k() {
        return (ObjectInfo) this.d.getSerializable("OBJECT_INFO");
    }

    public kx1(Bundle bundle) {
        super(bundle);
    }
}
