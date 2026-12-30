package co.istad.stockms.dto.category;

public record CategoryResponse(
        Integer id,
        String name,
        String icon,
        Integer parentId,
        String parentName
) {
}
