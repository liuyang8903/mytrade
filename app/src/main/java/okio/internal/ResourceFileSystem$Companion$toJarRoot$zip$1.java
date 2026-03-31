package okio.internal;

import defpackage.k61;
import defpackage.nv0;
import defpackage.x91;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes2.dex */
final class ResourceFileSystem$Companion$toJarRoot$zip$1 extends x91 implements nv0 {
    public static final ResourceFileSystem$Companion$toJarRoot$zip$1 INSTANCE = new ResourceFileSystem$Companion$toJarRoot$zip$1();

    ResourceFileSystem$Companion$toJarRoot$zip$1() {
        super(1);
    }

    @Override // defpackage.nv0
    public final Boolean invoke(ZipEntry zipEntry) {
        k61.e(zipEntry, "entry");
        return Boolean.valueOf(ResourceFileSystem.Companion.keepPath(zipEntry.getCanonicalPath()));
    }
}
