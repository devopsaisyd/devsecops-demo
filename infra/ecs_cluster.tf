resource "aws_ecs_cluster" "this" {
  name = "${var.environment}-ecs"
  setting { name = "containerInsights" value = "enabled" }
}

resource "aws_cloudwatch_log_group" "app" {
  name              = "/ecs/${var.app_name}-${var.environment}"
  retention_in_days = 14
}
