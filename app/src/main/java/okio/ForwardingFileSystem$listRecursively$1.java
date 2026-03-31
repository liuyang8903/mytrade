package okio;

import defpackage.k61;
import defpackage.nv0;
import defpackage.x91;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes2.dex */
final class ForwardingFileSystem$listRecursively$1 extends x91 implements nv0 {
    final /* synthetic */ ForwardingFileSystem this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ForwardingFileSystem$listRecursively$1(ForwardingFileSystem forwardingFileSystem) {
        super(1);
        this.this$0 = forwardingFileSystem;
    }

    @Override // defpackage.nv0
    public final Path invoke(Path path) {
        k61.e(path, "it");
        return this.this$0.onPathResult(path, "listRecursively");
    }
}
