/**
 * Татаж авч болох контентийг илэрхийлэх интерфейс.
 * EBook болон PremiumEBook энэ интерфейсийг хэрэгжүүлнэ.
 */
public interface Downloadable {

    /** Номыг татах. */
    void download();

    /** Татах холбоосыг буцаана. */
    String getDownloadUrl();

    /** Файлын хэмжээг MB-аар буцаана. */
    double getFileSizeMB();

    /**
     * default үйлдэл — хэрэгжүүлэх шаардлагагүй, интерфейсээс шууд ашиглана.
     * Татах мэдээллийг нэг мөрөнд нэгтгэж буцаана.
     */
    default String getDownloadSummary() {
        return String.format("%.1f MB  |  %s", getFileSizeMB(), getDownloadUrl());
    }
}
